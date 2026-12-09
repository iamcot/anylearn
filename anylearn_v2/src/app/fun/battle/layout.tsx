import type { Metadata } from 'next'
import { shareMeta } from '@/lib/seo/shareMeta'

// The pages are client components, so the link preview text lives here (config/shareCards.ts).
export const metadata: Metadata = shareMeta('battle')

export default function Layout({ children }: { children: React.ReactNode }) {
  return children
}
