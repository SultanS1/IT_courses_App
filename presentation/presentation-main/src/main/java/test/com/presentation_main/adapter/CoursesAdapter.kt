package test.com.presentation_main.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.test.core.adapterDelegate.DelegateAdapter
import com.test.core.adapterDelegate.DelegateAdapterItem
import test.com.common.extensions.addCurrencySign
import test.com.common.extensions.toFriendlyDate
import test.com.presentation_main.CourseItem
import test.com.presentation_main.databinding.ItemBannerBinding

class CoursesAdapter(
    private val onSaveClicked: (CourseItem) -> Unit
) : DelegateAdapter<CourseItem, CoursesAdapter.CourseViewHolder>(CourseItem::class.java) {

    inner class CourseViewHolder(private val binding: ItemBannerBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: CourseItem) {
            with(binding) {
                bannerTitleTextView.text = item.title
                bannerDescriptionTextView.text = item.text
                rateTextView.text = item.rate
                dateTextView.text = item.startDate.toFriendlyDate()
                priceTextView.text = item.price.addCurrencySign("₽")
                addFavouritesButton.setImageResource(
                    if(item.isFavourite) test.com.common.R.drawable.ic_bookmark_fill
                    else test.com.common.R.drawable.ic_bookmark)
                addFavouritesButton.setOnClickListener {
                    onSaveClicked(item)
                }
            }
        }
    }

    override fun createViewHolder(parent: ViewGroup): RecyclerView.ViewHolder {
        val binding = ItemBannerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding)
    }

    override fun bindViewHolder(
        model: CourseItem,
        viewHolder: CourseViewHolder,
        payloads: List<DelegateAdapterItem.Payloadable>
    ) {
        viewHolder.bind(model)
    }
}